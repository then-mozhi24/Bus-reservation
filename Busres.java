#include<stdio.h>
int main() {
    int a,n;
    printf("BUS ROUTE: TRICHY TO CHENNAI\n");
    printf("GVR-AC-400Rs\n");
    printf("TMT-AC-500Rs\n");
    printf("KPT-NON AC-300Rs\n");
    printf("Enter1 for GVR\n\t 2 for TMT\n\t 3 for KPT\n");
    scanf("%d",&a);
    switch(a)
    {
        case 1:
        printf("GVR Available seats 40\n");
        printf("enter  how many seats  you want\n ");
        scanf("%d",&n);
        if(n<=40){
        printf("No of seats booked:\t%d\n",n);
        }
        else{
            printf("unavailabe seats...please see the remaining buses...");
        }
        break;
        case 2:
        printf("TMT Available seats 40\n");
        printf("enter  how many seats  you want\n ");
        scanf("%d",&n);
        if(n<=40){
        printf("No of seats booked:\t%d\n",n);
        }
        else{
            printf("unavailabe seats...please see the remaining buses...");
        }
        break;
        case 3:
        printf("KPT Available seats 40\n");
        printf("enter  how many seats  you want\n ");
        scanf("%d",&n);
        if(n<=40){
        printf("No of seats booked:\t%d\n",n);
        }
        else{
            printf("unavailabe seats...please see the remaining buses...");
        }
        break;
        default:
        printf("wrong entry");
        break;
    }
    if(a<=3&&n<=40){
    char name[50];
    printf("Enter your name\n");
    scanf(" %[^\n]s",name);
    int mono;
    printf("enter your mobile number\n");
    scanf("%d",&mono);
    printf("--------------------------\n");
    printf("\tBUS RESERVATION\n");
    printf("--------------------------\n");
    printf("Name   : %s\n",name);
    printf("Mobile : %d\n",mono);
    printf("No of seats booked:\t%d\n",n);
    if(a==1)
    {
        printf("--------------------------\n");
        printf("\t\tGVR\n");
        printf("--------------------------\n");
        printf("From: Trichy To Chennai\n");
        printf("Amount per seat : 400\n");
        printf("No of seats booked:\t%d\n",n);
        printf("--------------------------\n");
        printf("Total\t\t\t: %d\n",n*400);
    }
     else if(a==2)
    {
        printf("--------------------------\n");
        printf("\t\tTMT\n");
        printf("--------------------------\n");
        printf("From: Trichy To Chennai\n");
        printf("Amount per seat : 500\n");
        printf("No of seats booked:\t%d\n",n);
        printf("--------------------------\n");
        printf("Total\t\t\t: %d\n",n*500);
    }
     else if(a==3)
    {
        printf("--------------------------\n");
        printf("\t\tKPT\n");
        printf("--------------------------\n");
        printf("From: Trichy To Chennai\n");
        printf("Amount per seat : 300\n");
        printf("No of seats booked:\t%d\n",n);
        printf("--------------------------\n");
        printf("Total\t\t\t: %d\n",n*300);
    }
    else
    {
     printf("Sorry...unavailable buses") ;  
    }
    
     printf("--------------------------\n");
     printf("***Thanks for using and have a safe journey***\n");
}
}
