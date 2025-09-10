public class Main {
    public static void main(String[] args) {
        Book WhiteNights = new Book.Builder()
                .setTitle("Белые ночи")
                .setAuthor("Ф.М.Достоевский")
                .setPages(162)
                .setHardcover(false)
                .build();

        Book CrimeAndPunisment = new Book.Builder()
                .setTitle("Преступление и наказание")
                .setAuthor("Ф.М.Достоевский")
                .setPages(792)
                .setHardcover(true)
                .build();

        Book TheGambler = new Book.Builder()
                .setTitle("Игрок")
                .setAuthor("Ф.М.Достоевский")
                .setPages(343)
                .setHardcover(false)
                .build();

        System.out.println(WhiteNights);
        System.out.println(CrimeAndPunisment);
        System.out.println(TheGambler);
    }
}