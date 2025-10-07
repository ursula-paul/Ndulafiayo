package com.ndulafiayo.community;

public class Community {
    private String StateName;
    private  String Capital;
    private String Knownfor;
    private  int numofLGA;
    private int population;


    public  Community( String StateName, String Capital, String Knownfor, int population, int numofLGA){
        this.StateName = StateName;
        this.Capital = Capital;
        this.Knownfor = Knownfor;
        this.numofLGA = numofLGA;
        this.population = population;
    }

    public  String getStateName(){
        return StateName;
    }

    public void setStateName(String stateName){
        this.StateName = StateName;
    }

    public String  getCapital(){
        return Capital;
    }

    public void setCapital(String capital){
        this.Capital = Capital;
    }

    public  String getKnownfor(){
        return Knownfor;
    }

    public void setKnownfor(String knownfor){
        this.Knownfor = Knownfor;
    }
    public int getNumofLGA(){
        return numofLGA;
    }
    public void setNumofLGA(int numofLGA){
        this.numofLGA = numofLGA;
    }

    public int getPopulation(){
        return population;
    }

    public void setPopulation(int population){
        this.population = population;
    }


    @Override
    public String toString() {
        return "Community{" +
                "stateName: '" + StateName + '\'' +
                ", capital: '" + Capital + '\'' +
                ", knownFor: '" + Knownfor + '\'' +
                ", population: " + population +
                ", numOfLGA: " + numofLGA +
                '}';
    }


}
