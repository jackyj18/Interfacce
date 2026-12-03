
public class Main {

    public static void main(String[] args) {

        Rettangolo rettangolo = new Rettangolo(8, 4);

        Triangolo triangolo = new Triangolo(8, 4);

        System.out.println("Area rettangolo: " + rettangolo.calcolaArea());

        System.out.println("Area triangolo: " + triangolo.calcolaArea());

    }
}
