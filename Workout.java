//
//  Ryan Fronczak
//

class Workout {
    String focus;
    double hours;
    int difficulty;
    int numberOfExercises;
    int numberOfPartners;
    
    static int numberOfWorkouts = 0;
    
    public Workout(String focus, double hours, int difficulty, int numberOfExercises, int numberOfPartners)
    {
        this.focus = focus;
        this.hours = hours;
        this.difficulty = difficulty;
        this.numberOfExercises = numberOfExercises;
        this.numberOfPartners = numberOfPartners;
        numberOfWorkouts++;
    }
    
    public static void removeWorkout()
    {
        numberOfWorkouts--;
    }
    
    @Override
    public String toString()
    {
        return "Workout:  " + focus + ",  " + hours + " hours,  " + difficulty + "/10,  " + numberOfExercises + " exercises,  " + numberOfPartners + " partners";
    }
    
    public void setFocus(String focus)
    {
        this.focus = focus;
    }
    
    public void setHours(double hours)
    {
        this.hours = hours;
    }
    
    public void setDifficulty(int difficulty)
    {
        this.difficulty = difficulty;
    }
    
    public void setNumberOfExercises(int numberOfExercises)
    {
        this.numberOfExercises = numberOfExercises;
    }
    
    public void setNumberOfPartners(int numberOfPartners)
    {
        this.numberOfPartners = numberOfPartners;
    }
}
