package week1.FactoryMethodPatternExample;

class PdfDocument implements Document {
    @Override
    public void open() {
        System.out.println("Opening PDF Document... Read-only mode.");
    }
    @Override
    public void close() {
        System.out.println("Closing PDF Document.");
    }
}
