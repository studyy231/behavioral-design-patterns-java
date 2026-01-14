package org.example.patterns.template;

public class PdfReport extends ReportGenerator {
    @Override
    protected void renderBody() {
        System.out.println("Rendering PDF body...");
    }

    @Override
    protected void export() {
        System.out.println("Exporting as PDF.\n");
    }
}
