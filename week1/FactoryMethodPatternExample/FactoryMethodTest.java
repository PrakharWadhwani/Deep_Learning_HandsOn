package week1.FactoryMethodPatternExample;

public class FactoryMethodTest {
    public static void main(String[] args) {
        System.out.println("--- Testing Factory Method Pattern --- \n");

        // 1. Create a Word Document using Word Factory
        DocumentFactory wordFactory = new WordDocumentFactory();
        Document doc1 = wordFactory.createDocument();
        doc1.open();
        doc1.close();
        System.out.println();

        // 2. Create a PDF Document using PDF Factory
        DocumentFactory pdfFactory = new PdfDocumentFactory();
        Document doc2 = pdfFactory.createDocument();
        doc2.open();
        doc2.close();
        System.out.println();

        // 3. Create an Excel Document using Excel Factory
        DocumentFactory excelFactory = new ExcelDocumentFactory();
        Document doc3 = excelFactory.createDocument();
        doc3.open();
        doc3.close();
    }
}
