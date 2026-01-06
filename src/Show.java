import java.util.ArrayList;

public class Show {
    protected String title;
    protected int duration;
    protected Director director;
    protected ArrayList<Actor> listofActors = new ArrayList<>();

    public Show(String title, int duration, Director director) {
        this.title = title;
        this.duration = duration;
        this.director = director;
    }

    public void printDirectorInfo() {
        System.out.println("ФИО Режиссера: " + director.getName() + " " + director.getSurname() );
    }

    public void printActors() {
        if (listofActors.isEmpty()) {
            System.out.println("К сожалению актеров нет");
            return;
        }
        for(Actor actor : listofActors) {
            System.out.println("Имя " + actor.getName() + " Фамилия " + actor.getSurname() + " Рост " + actor.getHeight() + " см)" );
        }
    }

    public void addActor(Actor actor) {
        if (listofActors.contains(actor)) {
            System.out.println("Данный актер " + actor.getSurname() + " уже участвует в постановке");
            return;
        }
        listofActors.add(actor);
    }

    public void replaceActor(Actor newActor, String oldSurname) {
        for (int i = 0; i < listofActors.size(); i++) {
            if (listofActors.get(i).getSurname().equals(oldSurname)) {
                listofActors.set(i, newActor);
                return;
            }
        }
        System.out.println("Актер : " + oldSurname + " отсутсвует.");
    }
}
