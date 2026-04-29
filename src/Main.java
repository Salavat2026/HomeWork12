public class Main {
    public static void main(String[] args) {
        System.out.println("Домашняя работа №12 (Объекты и классы)");
        //Автор
        Author danielDefoe = new Author("Даниель ", "Дефо ");
        Author mustaiKarim = new Author("Мустай ", "Карим");
        //Книга
        Book robinsonCrusoe = new Book("Робинзон Крузо", danielDefoe, 1719);
        Book childhood = new Book("Долгое-долгое детство", mustaiKarim, 1979);
        //Выводим в консоль (до изменений)
        System.out.println("Книга: " + robinsonCrusoe.getBookTitle() + ", Автор: " + danielDefoe.getFirstName() + danielDefoe.getLastName() + ", Год публикации: " + robinsonCrusoe.getPublishingYear());
        System.out.println("Книга: " + childhood.getBookTitle() + ", Автор: " + mustaiKarim.getFirstName() + mustaiKarim.getLastName() + ", Год публикации: " + childhood.getPublishingYear());
        //Изменяем год публикации
        childhood.setPublishingYear(1986);
        //Выводим в консоль (после изменений)
        System.out.println("Книга: " + childhood.getBookTitle() + ", Автор: " + mustaiKarim.getFirstName() + mustaiKarim.getLastName() + ", Год публикации: " + childhood.getPublishingYear());

    }


}