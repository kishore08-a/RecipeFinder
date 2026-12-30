import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> have = Recipe.readIngredients(sc);
        Recipe.showMatches(have);
        sc.close();
    }
}
