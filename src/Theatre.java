//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Theatre {
    public static void main(String[] args) {
        Actor firstActor = new Actor("Василий", "Васильев", gender.MALE, 176);
        Actor secondActor = new Actor("Петр", "Петров", gender.MALE, 191);
        Actor thirdActor = new Actor("Зося", "Зосевна", gender.FEMALE, 162);

        Director firstDirector = new Director("Иван", "Иванов", gender.MALE, 32);
        Director secondDirector = new Director("Людмила", "Людмиловна", gender.FEMALE, 5);

        Person autorMusic = new Person("Иоган", "Амадеус", gender.MALE);
        Person choreographer = new Person("Роза", "Штраус", gender.FEMALE);

        Show comedy = new Show("Комедийная пьесса", 160, firstDirector);
        Opera opera = new Opera("Отелло", 79, secondDirector, autorMusic, "Очень красивый текст оперы", 50);
        Ballet ballet = new Ballet("Гусиная речка", 60, firstDirector, autorMusic, "Вдохновляющая и чарующая ария", choreographer);

        comedy.addActor(firstActor);
        comedy.addActor(secondActor);

        opera.addActor(thirdActor);
        opera.addActor(firstActor);

        ballet.addActor(secondActor);
        ballet.addActor(thirdActor);

        System.out.println("\nАктеры представлений: ");
        System.out.println(comedy.title);
        comedy.printActors();
        System.out.println();
        System.out.println(opera.title);
        opera.printActors();
        System.out.println();
        System.out.println(ballet.title);
        ballet.printActors();

        System.out.println("\nЗамена актера: ");
        comedy.replaceActor(thirdActor, "Васильев");
        comedy.printActors();

        System.out.println("\nПытаемся заменить на несуществующего актера: ");
        ballet.replaceActor(secondActor, "Смит");
        ballet.printActors();

        System.out.println("\nЛибретто: ");
        opera.printLibretto();
        ballet.printLibretto();
    }
    }