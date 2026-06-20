package week1.FactoryMethodPatternExample;

class ExcelDocument implements Document {
    @Override
    public void open() {
        System.out.println("Opening Excel Spreadsheet... Loading sheets.");
    }
    @Override
    public void close() {
        System.out.println("Closing Excel Spreadsheet.");
    }
}
