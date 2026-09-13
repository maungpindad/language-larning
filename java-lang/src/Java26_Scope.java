public class Java26_Scope {
    // Class/global scope: bisa diakses oleh semua method static dalam class ini.
    static String classMessage = "Saya variabel class scope";
    static int count = 100;

    public static void main(String[] args) {
        System.out.println("=== Belajar Scope di Java ===");

        // 1) Akses class scope dari main
        System.out.println("Class message (dari main): " + classMessage);
        System.out.println("Count awal: " + count);

        // 2) Method scope + parameter scope
        showMethodScope("Budi");

        // 3) Block scope (if)
        showBlockScope();

        // 4) Loop scope
        showLoopScope();

        // 5) Variable shadowing
        showShadowing();

        System.out.println("Count akhir: " + count);
    }

    static void showMethodScope(String name) {
        // name adalah parameter scope (hanya hidup di method ini).
        int age = 21; // method/local scope
        System.out.println("\n[Method Scope]");
        System.out.println("Nama: " + name);
        System.out.println("Umur: " + age);

        // Mengubah class scope dari dalam method.
        count += 1;
        System.out.println("Count setelah diubah di showMethodScope: " + count);
    }

    static void showBlockScope() {
        boolean isStudent = true;
        System.out.println("\n[Block Scope - if]");

        if (isStudent) {
            String info = "Saya hanya ada di dalam blok if";
            System.out.println(info);
        }

        // info tidak bisa dipakai di sini karena scope-nya hanya di blok if.
    }

    static void showLoopScope() {
        System.out.println("\n[Loop Scope - for]");

        for (int i = 1; i <= 3; i++) {
            String step = "Iterasi ke-" + i;
            System.out.println(step);
        }

        // i dan step tidak bisa dipakai di luar for.
    }

    static void showShadowing() {
        System.out.println("\n[Shadowing]");

        int count = 10; // Menutupi (shadow) variabel class `count` di method ini.
        System.out.println("Count lokal (shadow): " + count);
        System.out.println("Count class (akses pakai nama class): " + Java26_Scope.count);
    }
}