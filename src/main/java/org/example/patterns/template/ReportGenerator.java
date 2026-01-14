package org.example.patterns.template;

public abstract class ReportGenerator {

    // template method
    public final void generate(String title) {
        fetchData();
        formatTitle(title);
        renderBody();
        export();
    }

    protected void fetchData() {
        System.out.println("Fetching data...");
    }

    protected void formatTitle(String title) {
        System.out.println("Title: " + title);
    }

    protected abstract void renderBody();
    protected abstract void export();
}
