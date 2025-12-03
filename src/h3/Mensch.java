package h3;

public class Mensch {

    public String name = "";
    public int gebJahr = 0;
    public int alter = 1;

    public void setName(String n) {
        name = n;
    }

    public void setGebJahr(int Jahr) {
        gebJahr = Jahr;
    }

    public void setAlter() {
        alter = 2025 - gebJahr;

    }

    public String getName() {
        return name;
    }

    public int getGebjahr() {
        return gebJahr;
    }

    public int getAlter() {
        return alter;
    }

}
