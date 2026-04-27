import java.nio.file.Files;
import java.util.*;
import java.util.stream.*;
import java.io.*;
import java.util.function.*;
import java.nio.file.Paths;

public class Main {
    public static int parseWithDefault(String value, int defaultValue) {
        return value.isEmpty() ? defaultValue : Integer.parseInt(value);
    }

    public static double parseWithDefault(String value, double defaultValue) {
        return value.isEmpty() ? defaultValue : Double.parseDouble(value);
    }

    public static void main(String[] args) throws FileNotFoundException, IOException {
        if (Integer.parseInt(args[1]) == 4) {
            System.out.println("noldu");
            calculate3(args[0]);
        }
        Stream<String> lines = Files.lines((Paths.get(args[0])));

        // List <String> bu = lines.skip(1).map(line->line.split(",",-1)).map(line->Arrays.stream(line).map(str->str.length()==0 ? "0":str).collect(Collectors.toList()));
        BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(new File(args[0]))));

        Function<String, Customer> mapToCourse = (line) -> {

            String[] p = line.split(",");
            return new Customer(
                    p.length > 0 ? p[0] : "",   // Check if index 0 exists
                    p.length > 1 ? Integer.parseInt(p[1]) : 0,
                    p.length > 2 ? p[2] : "",   // Check if index 2 exists
                    parseWithDefault(p.length > 3 ? p[3] : "", 0.0),
                    parseWithDefault(p.length > 4 ? p[4] : "", 0),
                    parseWithDefault(p.length > 5 ? p[5] : "", 0.0),
                    parseWithDefault(p.length > 6 ? p[6] : "", 0),
                    parseWithDefault(p.length > 7 ? p[7] : "", 0.0),
                    parseWithDefault(p.length > 8 ? p[8] : "", 0),
                    parseWithDefault(p.length > 9 ? p[9] : "", 0.0),
                    parseWithDefault(p.length > 10 ? p[10] : "", 0),
                    parseWithDefault(p.length > 11 ? p[11] : "", 0.0),
                    parseWithDefault(p.length > 12 ? p[12] : "", 0)
            );


        };

        Customer[] crs = br.lines().skip(1).map(mapToCourse).toArray(Customer[]::new);
        System.out.println("question 1: ");
        System.out.println(Stream.of(crs).filter(s -> s.name.charAt(0) == 'A').map(c -> c.numberOfE + c.numberOfA + c.numberOfD + c.numberOfC + c.numberOfB).reduce(0, Integer::sum) + "\n");

        System.out.println("question 2: ");
        double a = Stream.of(crs).map(c -> Arrays.asList(c.priceOfA, c.priceOfB, c.priceOfC, c.priceOfE, c.priceOfD).stream().reduce(Double::max).orElse(0.0)).reduce(Double::max).orElse(0.0);
        System.out.println(a + "\n");

        System.out.println("question 3: ");
        //crs.stream().filter(customer -> Arrays.asList(customer.priceOfA, customer.priceOfB, customer.priceOfC, customer.priceOfD, customer.priceOfE).contains(a)).map(cus->cus.purchaseDate).forEach(System.out::println);

        double b = Stream.of(crs).map(c -> c.priceOfA * c.numberOfA + c.priceOfB * c.numberOfB + c.priceOfC * c.numberOfC + c.priceOfE * c.numberOfE + c.priceOfD * c.numberOfD).reduce(Double::max).orElse(0.0);
        Stream.of(crs).filter(c -> c.priceOfA * c.numberOfA + c.priceOfB * c.numberOfB + c.priceOfC * c.numberOfC + c.priceOfE * c.numberOfE + c.priceOfD * c.numberOfD == b).map(cu -> cu.purchaseDate).forEach(System.out::println);

        System.out.println("question 4: ");


        char mostPopularProductBefore2000 = Arrays.asList('A', 'B', 'C', 'D', 'E').stream()
                .map(product -> new Object() {
                    char productChar = product;
                    int count = Stream.of(crs).filter(customer -> {
                                String[] p = customer.purchaseDate.split("/");
                                if (Integer.parseInt(p[2]) < 2000) return true;
                                else return false;
                            })
                            .map(customer -> getProductCount(customer, productChar))
                            .reduce(0, Integer::sum);
                })
                .reduce((entry1, entry2) -> entry1.count > entry2.count ? entry1 : entry2)
                .map(entry -> entry.productChar)
                .orElse('\0');  // Returns '\0' if no product found

        System.out.println(mostPopularProductBefore2000 + "\n");

        System.out.println("question 5: ");
        char mostPopularProductBefore200 = Arrays.asList('A', 'B', 'C', 'D', 'E').stream()
                .map(product -> new Object() {
                    char productChar = product;
                    int count = Stream.of(crs).filter(customer -> {
                                String[] p = customer.purchaseDate.split("/");
                                if (Integer.parseInt(p[2]) >= 2000) return true;
                                else return false;
                            })
                            .map(customer -> {
                                switch (product) {
                                    case 'A':
                                        return customer.numberOfA;
                                    case 'B':
                                        return customer.numberOfB;
                                    case 'C':
                                        return customer.numberOfC;
                                    case 'D':
                                        return customer.numberOfD;
                                    case 'E':
                                        return customer.numberOfE;
                                    default:
                                        return 0;
                                }
                            })
                            .reduce(0, Integer::sum);
                })
                .reduce((entry1, entry2) -> entry1.count < entry2.count ? entry1 : entry2)
                .map(entry -> entry.productChar)
                .orElse('\0');
        System.out.println(mostPopularProductBefore200 + "\n");


        System.out.println("question 6: ");
        Arrays.asList('A', 'B', 'C', 'D', 'E').stream()
                .map(product -> new Object() {
                    char productChar = product;
                    double aver = Stream.of(crs).map(customer -> {

                        switch (product) {
                            case 'A':
                                return customer.age;
                            case 'B':
                                return customer.age;
                            case 'C':
                                return customer.age;
                            case 'D':
                                return customer.age;
                            case 'E':
                                return customer.age;
                            default:
                                return 0;
                        }

                    }).reduce(Integer::sum).orElse(0);
                });
    }

    private static int getProductCount(Customer customer, char product) {
        switch (product) {
            case 'A':
                return customer.numberOfA;
            case 'B':
                return customer.numberOfB;
            case 'C':
                return customer.numberOfC;
            case 'D':
                return customer.numberOfD;
            case 'E':
                return customer.numberOfE;
            default:
                return 0;
        }

    }

    private static void calculate6(String csvFile) throws IOException {
        try (Stream<String> lines = Files.lines(Paths.get(csvFile))) {
            Integer[] first = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
            Integer[] totalProducts = lines
                    .skip(1)
                    .map(line -> line.split(",", -1))
                    .map(line -> Arrays.stream(line)
                            .map(str -> str.isEmpty() ? "0" : str)
                            .toArray(String[]::new))
                    .map(n -> new Integer[]{Integer.parseInt(n[4]) * Integer.parseInt(n[1]), Integer.parseInt(n[6]) * Integer.parseInt(n[1]), Integer.parseInt(n[8]) * Integer.parseInt(n[1]), Integer.parseInt(n[10]) * Integer.parseInt(n[1]), Integer.parseInt(n[12]) * Integer.parseInt(n[1]), Integer.parseInt(n[4]), Integer.parseInt(n[6]), Integer.parseInt(n[8]), Integer.parseInt(n[10]), Integer.parseInt(n[12])})
                    .reduce(first, (n1, n2) -> {
                        n1[0] += n2[0];
                        n1[1] += n2[1];
                        n1[2] += n2[2];
                        n1[3] += n2[3];
                        n1[4] += n2[4];
                        n1[5] += n2[5];
                        n1[6] += n2[6];
                        n1[7] += n2[7];
                        n1[8] += n2[8];
                        n1[9] += n2[9];
                        return n1;
                    });
            double mins = Double.min(Double.min(Double.min((double) totalProducts[0] / totalProducts[5], ((double) totalProducts[1]) / totalProducts[6]), Double.min(((double) totalProducts[2]) / totalProducts[7], ((double) totalProducts[3]) / totalProducts[8])), ((double) totalProducts[4]) / totalProducts[9]);
            if (mins == ((double) totalProducts[0]) / totalProducts[5]) {
                System.out.println("A");
            } else if (mins == ((double) totalProducts[1]) / totalProducts[6]) {
                System.out.println("B");
            } else if (mins == ((double) totalProducts[2]) / totalProducts[7]) {
                System.out.println("C");
            } else if (mins == ((double) totalProducts[3]) / totalProducts[8]) {
                System.out.println("D");
            } else if (mins == ((double) totalProducts[4]) / totalProducts[9]) {
                System.out.println("E");
            }
        }
    }

    private static void calculate3(String csvFile) throws IOException {
        try (Stream<String> lines = Files.lines(Paths.get(csvFile))) {

            long a = lines
                    .skip(1)
                    .map(line -> line.split(",", -1))
                    .map(line -> Arrays.stream(line)
                            .map(str -> str.isEmpty() ? "0" : str)
                            .toArray(String[]::new))
                    .filter(m -> (Integer.parseInt(m[4]) > 0 && Integer.parseInt(m[8]) > 0 && Integer.parseInt(m[6]) == 0) || (Integer.parseInt(m[4]) == 0 && Integer.parseInt(m[8]) > 0 && Integer.parseInt(m[6]) > 0)).count();
            Stream<String> lines1 = Files.lines(Paths.get(csvFile));
            long b = lines1
                    .skip(1)
                    .map(line -> line.split(",", -1))
                    .map(line -> Arrays.stream(line)
                            .map(str -> str.isEmpty() ? "0" : str)
                            .toArray(String[]::new))
                    .filter(customer -> {
                        String[] p = customer[2].split("/");
                        if (Integer.parseInt(p[2]) > 1950) return true;
                        else return false;
                    }).filter(m1 -> (Integer.parseInt(m1[4]) > 0 || Integer.parseInt(m1[8]) > 0 || Integer.parseInt(m1[6]) > 0)).count();
            System.out.println("heey");
            System.out.println(b / a);
        }
    }
}
