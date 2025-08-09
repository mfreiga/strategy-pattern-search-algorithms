package de.tum.in.ase.eist;

public class Policy {
    private final Context context;

    public Policy(Context context) {
        this.context = context;
    }

    public void configure(){
        var m = context.isChaptersSortedByName();

        if(!m){
            context.setSearchAlgorithm(new LinearSearch());
        }
        else{
            context.setSearchAlgorithm(new BinarySearch());
        }
    }
}