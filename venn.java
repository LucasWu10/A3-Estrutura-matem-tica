import java.util.*;

public class VennSolver {

    public static Set<Integer> readSet(Scanner sc, String name) {
        System.out.println("Digite os elementos do conjunto " + name +
                           " separados por espaço (ENTER = vazio):");
        String line = sc.nextLine().trim();

        Set<Integer> set = new TreeSet<>();
        if (line.isEmpty()) return set;

        for (String p : line.split("\\s+")) {
            try {
                set.add(Integer.parseInt(p));
            } catch (Exception e) {}
        }
        return set;
    }

    @SafeVarargs
    public static Set<Integer> union(Set<Integer>... sets) {
        Set<Integer> result = new TreeSet<>();
        for (Set<Integer> s : sets) result.addAll(s);
        return result;
    }

    @SafeVarargs
    public static Set<Integer> intersection(Set<Integer>... sets) {
        if (sets.length == 0) return new TreeSet<>();
        Set<Integer> result = new TreeSet<>(sets[0]);
        for (Set<Integer> s : sets) result.retainAll(s);
        return result;
    }

    @SafeVarargs
    public static Set<Integer> difference(Set<Integer> base, Set<Integer>... others) {
        Set<Integer> result = new TreeSet<>(base);
        for (Set<Integer> s : others) result.removeAll(s);
        return result;
    }

    public static Set<Integer> exactlyOne(Set<Integer> A, Set<Integer> B,
                                          Set<Integer> C, Set<Integer> D) {

        Set<Integer> all = union(A, B, C, D);
        Set<Integer> result = new TreeSet<>();

        for (int x : all) {
            int count = 0;
            if (A.contains(x)) count++;
            if (B.contains(x)) count++;
            if (C.contains(x)) count++;
            if (D.contains(x)) count++;
            if (count == 1) result.add(x);
        }
        return result;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("\n=== PROGRAMA DIAGRAMA DE VENN (4 CONJUNTOS) ===\n");

        Set<Integer> A = readSet(sc, "A");
        Set<Integer> B = readSet(sc, "B");
        Set<Integer> C = readSet(sc, "C");
        Set<Integer> D = readSet(sc, "D");

        System.out.println("\n======= RESULTADOS =======\n");

        System.out.println("A = " + A);
        System.out.println("B = " + B);
        System.out.println("C = " + C);
        System.out.println("D = " + D + "\n");

        System.out.println("União A ∪ B ∪ C ∪ D = " + union(A,B,C,D));
        System.out.println("A ∩ B = " + intersection(A,B));
        System.out.println("A ∩ C = " + intersection(A,C));
        System.out.println("A ∩ D = " + intersection(A,D));
        System.out.println("B ∩ C = " + intersection(B,C));
        System.out.println("B ∩ D = " + intersection(B,D));
        System.out.println("C ∩ D = " + intersection(C,D));

        System.out.println("A ∩ B ∩ C = " + intersection(A,B,C));
        System.out.println("A ∩ B ∩ C ∩ D = " + intersection(A,B,C,D));

        System.out.println("A - (B ∪ C ∪ D) = " + difference(A, union(B,C,D)));

        System.out.println("Elementos em exatamente UM conjunto = " +
                           exactlyOne(A,B,C,D));

        System.out.println("\nFim do programa.");
        sc.close();
    }
}