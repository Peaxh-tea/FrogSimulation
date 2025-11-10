public class FrogSimulation {
    private int goalDistance = 0;
    private int maxHops = 0;
    public FrogSimulation(int dist, int numHops){
        goalDistance = dist;
        maxHops = numHops;
    }
    private int hopDistance(){
        if (Math.random()< 0.5) return ((int)(Math.random()*99)+1);
        return -((int)(Math.random()*99)+1);
    }
    public boolean simulate(){
        int distance = 0;
        for (int i = 0; i < maxHops; i++) distance += hopDistance();
        return (distance >= goalDistance);
    }
    public double runSimulations(int num){
        double sucesses = 0.0;
        for (int i = 0; i < num; i++) {
            if (simulate()) sucesses++;
        }
        return sucesses;
    }
}
