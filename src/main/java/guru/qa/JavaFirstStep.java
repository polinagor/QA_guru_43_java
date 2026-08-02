package guru.qa;

public class JavaFirstStep {
    public static void main(String[] args) {
        int A = 8;
        int B = 33;
        int C = Integer.MAX_VALUE;
        double D = 35.74;
        double E = Double.MAX_VALUE;

        System.out.println(A + B);
        System.out.println(A - B);
        System.out.println(A * B);
        System.out.println(B / A);

        System.out.println(A + D);
        System.out.println(D - B);
        System.out.println(A * D);
        System.out.println(D / A);

        System.out.println(A > B);
        System.out.println(A < B);
        System.out.println(B != D);
        System.out.println(A == B);
        System.out.println(D >= B);
        System.out.println(D == D);
        System.out.println(E <= B);

        System.out.println(C + E);


        int age = 33;

        if (age >= 30 && age <= 38) {
            System.out.println("Результат: слегка за 30");
        } else if (age >= 39 && age <= 45) {
            System.out.println("Результат: сильно за 30");
        } else {
            System.out.println("Возраст не попадает в заданные категории.");
        }

    }
}
