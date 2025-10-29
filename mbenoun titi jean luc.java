/**
 * Implémentation complète des principes SOLID
 * Auteur: Jean-Luc
 * GitHub: https://github.com/jean-luc12/solid-principles-implementation
 */

// ============================================================================
// PRINCIPE SRP (Single Responsibility Principle)
// ============================================================================

// Version ne respectant pas le SRP
class BookSRPBad {
    private String title;
    private String author;
    private String content;

    public BookSRPBad(String title, String author, String content) {
        this.title = title;
        this.author = author;
        this.content = content;
    }

    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getContent() { return content; }

    public void printToScreen() {
        System.out.println("Titre: " + title);
        System.out.println("Auteur: " + author);
        System.out.println("Contenu: " + content);
    }

    public void saveToDatabase() {
        System.out.println("Sauvegarde du livre '" + title + "' en base de données...");
    }

    public void emprunter(String lecteur) {
        System.out.println("Emprunt du livre '" + title + "' par " + lecteur);
    }
}

// Version respectant le SRP
class BookSRPGood {
    private String title;
    private String author;
    private String content;

    public BookSRPGood(String title, String author, String content) {
        this.title = title;
        this.author = author;
        this.content = content;
    }

    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getContent() { return content; }
}

class BookPrinter {
    public void printToScreen(BookSRPGood book) {
        System.out.println("Titre: " + book.getTitle());
        System.out.println("Auteur: " + book.getAuthor());
        System.out.println("Contenu: " + book.getContent());
    }
}

class BookRepository {
    public void saveToDatabase(BookSRPGood book) {
        System.out.println("Sauvegarde du livre '" + book.getTitle() + "' en base de données...");
    }
}

class BookService {
    public void emprunter(BookSRPGood book, String lecteur) {
        System.out.println("Emprunt du livre '" + book.getTitle() + "' par " + lecteur);
    }
}

// ============================================================================
// PRINCIPE OCP (Open/Closed Principle)
// ============================================================================

// Version ne respectant pas l'OCP
class RectangleOCPBad {
    private double width;
    private double height;
    
    public RectangleOCPBad(double width, double height) {
        this.width = width;
        this.height = height;
    }
    
    public double getWidth() { return width; }
    public double getHeight() { return height; }
}

class CircleOCPBad {
    private double radius;
    
    public CircleOCPBad(double radius) {
        this.radius = radius;
    }
    
    public double getRadius() { return radius; }
}

class AreaCalculatorOCPBad {
    public double calculateArea(Object shape) {
        if (shape instanceof RectangleOCPBad) {
            RectangleOCPBad rectangle = (RectangleOCPBad) shape;
            return rectangle.getWidth() * rectangle.getHeight();
        } else if (shape instanceof CircleOCPBad) {
            CircleOCPBad circle = (CircleOCPBad) shape;
            return Math.PI * circle.getRadius() * circle.getRadius();
        }
        throw new IllegalArgumentException("Unknown shape");
    }
}

// Version respectant l'OCP
interface ShapeOCPGood {
    double calculateArea();
}

class RectangleOCPGood implements ShapeOCPGood {
    private double width;
    private double height;
    
    public RectangleOCPGood(double width, double height) {
        this.width = width;
        this.height = height;
    }
    
    @Override
    public double calculateArea() {
        return width * height;
    }
}

class CircleOCPGood implements ShapeOCPGood {
    private double radius;
    
    public CircleOCPGood(double radius) {
        this.radius = radius;
    }
    
    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }
}

class AreaCalculatorOCPGood {
    public double calculateArea(ShapeOCPGood shape) {
        return shape.calculateArea();
    }
}

// ============================================================================
// PRINCIPE LSP (Liskov Substitution Principle)
// ============================================================================

// Version ne respectant pas le LSP
class RectangleLSPBad {
    protected int width;
    protected int height;
    
    public void setWidth(int width) {
        this.width = width;
    }
    
    public void setHeight(int height) {
        this.height = height;
    }
    
    public int getArea() {
        return width * height;
    }
}

class SquareLSPBad extends RectangleLSPBad {
    @Override
    public void setWidth(int width) {
        super.setWidth(width);
        super.setHeight(width);
    }
    
    @Override
    public void setHeight(int height) {
        super.setWidth(height);
        super.setHeight(height);
    }
}

// Version respectant le LSP
interface ShapeLSPGood {
    int getArea();
}

class RectangleLSPGood implements ShapeLSPGood {
    private int width;
    private int height;
    
    public RectangleLSPGood(int width, int height) {
        this.width = width;
        this.height = height;
    }
    
    public void setWidth(int width) {
        this.width = width;
    }
    
    public void setHeight(int height) {
        this.height = height;
    }
    
    @Override
    public int getArea() {
        return width * height;
    }
}

class SquareLSPGood implements ShapeLSPGood {
    private int side;
    
    public SquareLSPGood(int side) {
        this.side = side;
    }
    
    public void setSide(int side) {
        this.side = side;
    }
    
    @Override
    public int getArea() {
        return side * side;
    }
}

// ============================================================================
// PRINCIPE ISP (Interface Segregation Principle)
// ============================================================================

// Version ne respectant pas l'ISP
interface WorkerISPBad {
    void work();
    void eat();
}

class HumanWorkerISPBad implements WorkerISPBad {
    @Override
    public void work() {
        System.out.println("Les humains travaillent");
    }
    
    @Override
    public void eat() {
        System.out.println("Les humains mangent");
    }
}

class RobotWorkerISPBad implements WorkerISPBad {
    @Override
    public void work() {
        System.out.println("Les Robots travaillent sans fatigue");
    }
    
    @Override
    public void eat() {
        throw new UnsupportedOperationException("Les Robots ne mangent pas");
    }
}

// Version respectant l'ISP
interface WorkableISPGood {
    void work();
}

interface EatableISPGood {
    void eat();
}

class HumanWorkerISPGood implements WorkableISPGood, EatableISPGood {
    @Override
    public void work() {
        System.out.println("Les humains travaillent");
    }
    
    @Override
    public void eat() {
        System.out.println("Les humains mangent");
    }
}

class RobotWorkerISPGood implements WorkableISPGood {
    @Override
    public void work() {
        System.out.println("Les Robots travaillent sans fatigue");
    }
}

// ============================================================================
// PRINCIPE DIP (Dependency Inversion Principle)
// ============================================================================

// Version ne respectant pas le DIP
class MySQLDatabaseDIPBad {
    public void save(String data) {
        System.out.println("Saving to MySQL: " + data);
    }
}

class OrderProcessorDIPBad {
    private MySQLDatabaseDIPBad database;
    
    public OrderProcessorDIPBad() {
        this.database = new MySQLDatabaseDIPBad();
    }
    
    public void processOrder(String order) {
        database.save(order);
    }
}

// Version respectant le DIP
interface DatabaseDIPGood {
    void save(String data);
}

class MySQLDatabaseDIPGood implements DatabaseDIPGood {
    @Override
    public void save(String data) {
        System.out.println("Saving to MySQL: " + data);
    }
}

class PostgreSQLDatabaseDIPGood implements DatabaseDIPGood {
    @Override
    public void save(String data) {
        System.out.println("Saving to PostgreSQL: " + data);
    }
}

class OrderProcessorDIPGood {
    private DatabaseDIPGood database;
    
    public OrderProcessorDIPGood(DatabaseDIPGood database) {
        this.database = database;
    }
    
    public void processOrder(String order) {
        database.save(order);
    }
}

// ============================================================================
// CLASSE PRINCIPALE POUR TESTER TOUT
// ============================================================================

public class SolidPrinciplesImplementation {
    public static void main(String[] args) {
        System.out.println("=== TEST DES PRINCIPES SOLID ===\n");
        
        // Test SRP
        System.out.println("1. TEST SRP:");
        BookSRPBad bookBad = new BookSRPBad("Titre", "Auteur", "Contenu");
        bookBad.printToScreen();
        bookBad.saveToDatabase();
        bookBad.emprunter("Jean");
        
        BookSRPGood bookGood = new BookSRPGood("Titre", "Auteur", "Contenu");
        BookPrinter printer = new BookPrinter();
        BookRepository repository = new BookRepository();
        BookService service = new BookService();
        printer.printToScreen(bookGood);
        repository.saveToDatabase(bookGood);
        service.emprunter(bookGood, "Jean");
        
        // Test OCP
        System.out.println("\n2. TEST OCP:");
        AreaCalculatorOCPBad calcBad = new AreaCalculatorOCPBad();
        RectangleOCPBad rectBad = new RectangleOCPBad(5, 4);
        CircleOCPBad circleBad = new CircleOCPBad(3);
        System.out.println("Rectangle area (bad): " + calcBad.calculateArea(rectBad));
        System.out.println("Circle area (bad): " + calcBad.calculateArea(circleBad));
        
        AreaCalculatorOCPGood calcGood = new AreaCalculatorOCPGood();
        RectangleOCPGood rectGood = new RectangleOCPGood(5, 4);
        CircleOCPGood circleGood = new CircleOCPGood(3);
        System.out.println("Rectangle area (good): " + calcGood.calculateArea(rectGood));
        System.out.println("Circle area (good): " + calcGood.calculateArea(circleGood));
        
        // Test LSP
        System.out.println("\n3. TEST LSP:");
        RectangleLSPBad rectLSPBad = new RectangleLSPBad();
        rectLSPBad.setWidth(5);
        rectLSPBad.setHeight(4);
        System.out.println("Rectangle area: " + rectLSPBad.getArea());
        
        RectangleLSPBad squareLSPBad = new SquareLSPBad();
        squareLSPBad.setWidth(5);
        squareLSPBad.setHeight(4);
        System.out.println("Square area (bad LSP): " + squareLSPBad.getArea());
        
        RectangleLSPGood rectLSPGood = new RectangleLSPGood(5, 4);
        SquareLSPGood squareLSPGood = new SquareLSPGood(4);
        System.out.println("Rectangle area (good): " + rectLSPGood.getArea());
        System.out.println("Square area (good): " + squareLSPGood.getArea());
        
        // Test ISP
        System.out.println("\n4. TEST ISP:");
        HumanWorkerISPBad humanBad = new HumanWorkerISPBad();
        humanBad.work();
        humanBad.eat();
        
        RobotWorkerISPBad robotBad = new RobotWorkerISPBad();
        robotBad.work();
        try {
            robotBad.eat();
        } catch (UnsupportedOperationException e) {
            System.out.println("Erreur: " + e.getMessage());
        }
        
        HumanWorkerISPGood humanGood = new HumanWorkerISPGood();
        humanGood.work();
        humanGood.eat();
        
        RobotWorkerISPGood robotGood = new RobotWorkerISPGood();
        robotGood.work();
        
        // Test DIP
        System.out.println("\n5. TEST DIP:");
        OrderProcessorDIPBad orderBad = new OrderProcessorDIPBad();
        orderBad.processOrder("Commande test");
        
        MySQLDatabaseDIPGood mysql = new MySQLDatabaseDIPGood();
        OrderProcessorDIPGood orderGood = new OrderProcessorDIPGood(mysql);
        orderGood.processOrder("Commande test");
        
        PostgreSQLDatabaseDIPGood postgres = new PostgreSQLDatabaseDIPGood();
        OrderProcessorDIPGood orderGood2 = new OrderProcessorDIPGood(postgres);
        orderGood2.processOrder("Commande test");
        
        System.out.println("\n=== TESTS TERMINÉS ===");
    }
}