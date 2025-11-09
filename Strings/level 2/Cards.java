import java.util.*;
class Cards{
	public static String[] Caards(){
	    String[] suits={"Hearts", "Diamonds", "Clubs", "Spades" };
		String[] ranks={"2", "3", "4", "5", "6", "7", "8", "9", "10", "Jack", "Queen", "King","Ace"};
		int numOfCards = suits.length * ranks.length;
		String[] cards=new String[numOfCards];
		int k=0;
		for(int i=0;i<suits.length;i++){
		    for(int j=0;j<ranks.length;j++){
			    cards[k]=ranks[j]+" of "+suits[i];
				k++;
			}
		}
		return cards;
	}
	public static void shuffle(int n,int x){
	    String[] cards=Caards();
		String temp="";
		for(int i=0;i<n;i++){
		    int randomCardNumber = i + (int) (Math.random() * (n - i));
			temp=cards[i];
			cards[i]=cards[randomCardNumber];
			cards[randomCardNumber]=temp;
		}
		String[][] players=new String[x][n/x];
		int index = 0;
        for (int i = 0; i < x; i++) {
            for (int j = 0; j < n / x; j++) {
                players[i][j] = cards[index++];
            }
        }
		for(int i=0;i<n;i++)
            System.out.println(""+(i+1)+" person "+Arrays.toString(players[i]));		
	}
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
	    int n=sc.nextInt();
		int x=sc.nextInt();
		shuffle(n,x);
	}
}		   