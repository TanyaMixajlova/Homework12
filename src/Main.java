//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Author Gogol = new Author("Николай", "Гоголь");
        Author Chekhov = new Author("Антон", "Чехов");
        System.out.println(Gogol.getName() + " " + Gogol.getSurname());
        System.out.println(Chekhov.getName() + " " + Chekhov.getSurname());
        Book Book1 = new Book("Ревизор", Gogol, 1836);
        Book Book2 = new Book("Дама с собачкой", Chekhov, 1899);
        System.out.println("Название книги = " + Book1.getBookName() + " Автор = " + Gogol + " Год публикации = " + Book1.getYearOfPublication());
        System.out.println("Название книги = " + Book2.getBookName() + " Автор = " + Chekhov + " Год публикации = " + Book2.getYearOfPublication());
        Book2.setYearOfPublication(2000);
        System.out.println("Год изменения публикации книги " + Book2.getBookName() + " " + Book2.getYearOfPublication());
    }
}