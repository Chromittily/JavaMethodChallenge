public class MethodChallenge {

    /**
     * Goal: Call both methods to display results for  the scores 1500, 1000, 500, 100, and 25.*/
    public static void main(String[] args){

        displayHighScorePosition("Tim", calculateHighScorePosition(1500));
        displayHighScorePosition("Tommy", calculateHighScorePosition(1000));
        displayHighScorePosition("Tiana", calculateHighScorePosition(500));
        displayHighScorePosition("Tina", calculateHighScorePosition(100));
        displayHighScorePosition("Bob", calculateHighScorePosition(25));
    }
    /**
     * This  method prints a message of the postion the player is in the High Score List.
     * @param name The player's name.
     * @param position The player's position in a high score list.*/
    public static void displayHighScorePosition(String name, int position){
        System.out.println(name + " managed to get into postion " + position + " on the high score list.");
    }
    /**
     * Method returns a number between 1 and 4, based on the following score values:
     * Score >= 1000 results in 1.
     * Score >= 500 && Score < 1000 results in 2.
     * Score >= 100 && Score < 500 results in 3.
     * All other Scores results in 4.
     *
     * @param score The player's score.*/
    public static int calculateHighScorePosition(int score){
        /** if(score >= 1000){
            return 1;
        }else if(score >= 500 && score < 1000){
            return 2;
        }else if(score >= 100 && score < 500){
            return 3;
        }else{
            return 4;
        } */

        // Version for readability.
        int position = 4;
        if(score >= 1000){
            position = 1;
        }else if(score >= 500){
            position = 2;
        }else if(score >= 100){
            position = 3;
        }
        return position;

    }



}


