package org.example.patterns.template;

public class HtmlReport extends ReportGenerator {
    @Override
    protected void renderBody() {
        System.out.println("Rendering HTML body...");
    }

    @Override
    protected void export() {
        System.out.println("Exporting as HTML.\n");
    }
}
