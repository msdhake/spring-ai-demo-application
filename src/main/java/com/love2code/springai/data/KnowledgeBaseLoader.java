package com.love2code.springai.data;

import jakarta.annotation.PostConstruct;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SimpleVectorStore;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class KnowledgeBaseLoader {

    private final SimpleVectorStore vectorStore;

    public KnowledgeBaseLoader(SimpleVectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }

    @PostConstruct
    public void init() {

        List<Document> docs = List.of(

                new Document("""
    Employee Leave Policy:
    Every full-time employee is entitled to 24 paid leave days per year.
    Leave must be approved by the reporting manager at least 3 days in advance.
    Sick leave can be taken without prior approval but must be informed on the same day.
    Unused leave can be carried forward up to 12 days per year.
    """),

                new Document("""
    Work From Home Policy:
    Employees are allowed to work from home up to 2 days per week.
    Work from home must be approved by the manager.
    Employees must be available during working hours and attend all meetings.
    Misuse of WFH policy may result in revocation of privileges.
    """),

                new Document("""
    Salary and Payroll Policy:
    Salaries are credited on the 1st of every month.
    Deductions include tax, insurance, and unpaid leave.
    Performance bonuses are reviewed quarterly.
    Salary slips are available in the employee portal.
    """),

                new Document("""
    Performance Review Policy:
    Employee performance is reviewed twice a year.
    Ratings are based on quality of work, punctuality, and team collaboration.
    Poor performance may lead to improvement plans or training programs.
    """),

                new Document("""
    Exit and Resignation Policy:
    Employees must provide a 30-day notice period before resignation.
    All company assets must be returned before final settlement.
    Exit interviews are mandatory for all departing employees.
    """),

                new Document("""
    Code of Conduct:
    Employees must maintain professionalism and respect in the workplace.
    Harassment or discrimination of any kind is strictly prohibited.
    Violation may result in disciplinary action including termination.
    """)
        );

        vectorStore.add(docs);
    }
}
