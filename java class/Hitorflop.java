import java.util.Scanner;
public class Hitorflop {
    public static int calculatescore(String name,int hit,int avg, int flop){
        return (hit *10)+(avg*5)+(flop*-5);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //Her0 1:
        String hero1Name = sc.next();
        int hero1Hits = sc.nextInt();
        int hero1avgs = sc.nextInt();
        int hero1flops = sc.nextInt();
        int score1 = calculatescore(hero1Name, hero1Hits, hero1avgs, hero1flops);
        //Her0 2 :
        String hero2Name = sc.next();
        int hero2Hits = sc.nextInt();
        int hero2avgs = sc.nextInt();
        int hero2flops = sc.nextInt();
        int score2 = calculatescore(hero2Name, hero2Hits, hero2avgs, hero2flops);
        String bestHero;
        int bestScore;
        if(score1>score2){
            bestHero = hero1Name;
            bestScore = score1;
        }
        else{
            bestHero = hero2Name;
            bestScore = score2;
        }
        System.out.println("The best hero is: "+bestHero+ " with a score of "+bestScore);
    }
}