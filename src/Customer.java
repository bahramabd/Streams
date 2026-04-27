public class Customer {
    public String name;
    public int age;
    public String purchaseDate;
    public int numberOfA;
    public double priceOfA;
    public int numberOfB;
    public double priceOfB;
    public int numberOfC;
    public double priceOfC;
    public int numberOfD;
    public double priceOfD;
    public int numberOfE;
    public double priceOfE;

    public String getPurchaseDate() {
        return this.purchaseDate;
    }

    public Customer(String name, int age, String purchaseDate, double priceOfA, int numberOfA,
                    double priceOfB, int numberOfB, double priceOfC, int numberOfC,
                    double priceOfD, int numberOfD, double priceOfE, int numberOfE) {
        this.name = name;
        this.age = age;
        this.purchaseDate = purchaseDate;
        this.numberOfA = numberOfA;
        this.priceOfA = priceOfA;
        this.numberOfB = numberOfB;
        this.priceOfB = priceOfB;
        this.numberOfC = numberOfC;
        this.priceOfC = priceOfC;
        this.numberOfD = numberOfD;
        this.priceOfD = priceOfD;
        this.numberOfE = numberOfE;
        this.priceOfE = priceOfE;
    }

    // Getters and setters for all fields

    @Override
    public String toString() {
        return "Customer{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", purchaseDate=" + purchaseDate +
                ", numberOfA=" + numberOfA +
                ", priceOfA=" + priceOfA +
                ", numberOfB=" + numberOfB +
                ", priceOfB=" + priceOfB +
                ", numberOfC=" + numberOfC +
                ", priceOfC=" + priceOfC +
                ", numberOfD=" + numberOfD +
                ", priceOfD=" + priceOfD +
                ", numberOfE=" + numberOfE +
                ", priceOfE=" + priceOfE +
                '}';
    }
}
