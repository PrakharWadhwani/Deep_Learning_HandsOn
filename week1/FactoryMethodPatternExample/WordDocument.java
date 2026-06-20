package week1.FactoryMethodPatternExample;

class WordDocument implements Document {
    @Override
    public void open() {
        System.out.println("Opening Word Document... Editing enabled.");
    }
    @Override
    public void close() {
        System.out.println("Closing Word Document... Progress saved.");
    }
}