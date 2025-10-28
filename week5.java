public class week5 {
    public static void main(String[] args) {
    System.out.println("Hello, Week 5!");
    Scanner myObj = new Scanner(System.in);
    double luas;
    double keliling;
    double alas;
    double tinggi;
    double sisia, sisib, sisic;
    System.out.println("Masukkan alas:");
    alas = myObj.nextDouble();
    System.out.println("Masukkan tinggi:");
    tinggi = myObj.nextDouble();
    luas = 0.5 * alas * tinggi;
    keliling = alas + 2 * Math.sqrt((alas * alas) + (tinggi * tinggi));
    System.out.println("Luas segitiga: " + luas);
    System.out.println("Keliling segitiga: " + keliling);
    System.out.println("Masukkan sisi a:");
    sisia = myObj.nextDouble();
    System.out.println("Masukkan sisi b:");
    sisib = myObj.nextDouble();
    System.out.println("Masukkan sisi c:");
    sisic = myObj.nextDouble();
    keliling = sisia + sisib + sisic;
    double s = keliling / 2;

        

    }
}