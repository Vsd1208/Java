#include <stdio.h>
int main()
{
    int MAX=100,LEN=100,i=0;
    char name[MAX][LEN];
    int price[MAX],afford[MAX];
    int items,dollar;
    scanf("%d",&dollar);
    int dollars=dollar;
    scanf("%d",&items);
    for(i=0;i<items;i++){
        scanf("%s",name[i]);
        scanf("%d",&price[i]);
         afford[i]=price[i];
    }
    for(i=0;i<items-1;i++){
        for(int j=0;j<items-i-1;j++){
            int t;
            if(price[j]>price[j+1]){
                t=price[j];
                price[j]=price[j+1];
                price[j+1]=t;
            }
        }
    }
    for(i=0;i<items;i++){
        int k=-1;
         for(int j=0;j<items;j++){
                if(afford[i]==price[j])
                k=j;
            }
        if(afford[k]<dollar){
            dollar-=afford[k];
            printf("I can afford %s\n",name[k]);
        }
        else
        printf("I can't afford %s\n",name[k]);
    }
    if(dollars==dollar)
    printf("I need more Dollar!");
    else
    printf("%d",dollar);

	return 0;
}