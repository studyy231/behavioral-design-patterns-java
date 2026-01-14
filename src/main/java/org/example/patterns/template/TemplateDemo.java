package org.example.patterns.template;

public class TemplateDemo {
    public static void run() {
        System.out.println("---- Template Method ----");

        ReportGenerator pdf = new PdfReport();
        pdf.generate("Sales Q1");

        ReportGenerator html = new HtmlReport();
        html.generate("Sales Q1");

        System.out.println();
    }
}
