package com.love2code.springai.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.SimpleVectorStore;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;

@Service
public class RagService {

    private final SimpleVectorStore vectorStore;
    private final ChatClient chatClient;

    public RagService(SimpleVectorStore vectorStore, OllamaChatModel ollamaModel) {
        this.vectorStore = vectorStore;
        this.chatClient = ChatClient.create(ollamaModel);
    }

    public String ask(String question) {

        var request = SearchRequest.builder()
                .query(question)
                .topK(3)
                .build();

        var results = vectorStore.similaritySearch(request);

        if (results.isEmpty()) {
            return "I don't have enough information in the HR policies.";
        }

        String context = results.stream()
                .map(doc -> doc.getFormattedContent())
                .collect(Collectors.joining("\n"));

        String prompt = """
              You are an HR assistant.

             Rules:
                - Answer ONLY using the provided context.
                - Do NOT say "based on context", "according to the document", or similar phrases.
                - Do NOT use external knowledge.
                - Give a direct, short, and clear answer.
                - Do NOT guess.
                - If the answer is found in context, rewrite it in a simple sentence.
                - If answer is not found in context, reply exactly:
                   "I don't have enough information in the HR policies."

                Context:
                    %s

                Question:
                %s

                Answer:
                """.formatted(context, question);

        return chatClient.prompt(prompt)
                .call()
                .content();
    }
}
