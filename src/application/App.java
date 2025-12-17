package application;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

import entities.Contribuintes;
import entities.Pfisica;
import entities.Pjuridica;

public class App {
    public static void main(String[] args) throws Exception {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        List<Contribuintes> contri = new ArrayList<>();

        System.out.print("Quantos contribuintes? ");
        int n = sc.nextInt();

        for(int i = 0; i < n; i++){
            System.out.printf("Contribuinte #%d\n",i + 1);
            System.out.print("Pessoa fisica ou juridica (f/j)? ");
            char p = sc.next().charAt(0);
            System.out.print("Nome: ");
            String name = sc.next();
            System.out.print("Renda: ");
            Double income = sc.nextDouble();
            if (p == 'f') {
                System.out.print("Gasto Hospital: ");
                Double healthg = sc.nextDouble();
                contri.add(new Pfisica(name, income, healthg));
            }
            else if (p == 'j'){
                System.out.print("Funcionarios: ");
                int fnum = sc.nextInt();
                contri.add(new Pjuridica(name, income, fnum));
            }
        }

        for (Contribuintes contribuintes : contri) {
            System.out.println(contribuintes.getName() + ": $" + contribuintes.tax());
        }

        double sum = 0.0;
        for (Contribuintes contribuintes : contri) {
            sum += contribuintes.tax();
        }
        System.out.printf("TOTAL TAXES: $ %.2f\n", sum);
        sc.close();
    }
}
