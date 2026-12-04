
class Main {

    static void delete(int a[], int n, int pos) {

        for (int i = pos; i < n - 1; i++) {
            a[i] = a[i + 1];
        }
        n--;

        System.out.println("After Deletion:");

        for (int i = 0; i < n; i++) {
            System.out.print(a[i] + " ");
        }
    }
    public static void main(String args[]) {

        int a[] = {10, 20, 30, 40, 50};

        int n = 5;
        int pos = 2;

        delete(a, n, pos);
    }
}
