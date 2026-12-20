int calPoints(char** operations, int operationsSize) {
    int st[100001],top = -1,sum = 0;
    for(int i=0;i<operationsSize;i++){
        char ch = operations[i][0];
        if(ch != 'C' && ch != 'D' && ch != '+'){
            st[++top] = atoi(operations[i]);
        }
        else if(ch == 'C'){
            top--;
        }
        else if(ch == 'D'){
            int d = st[top]*2;
            st[++top] = d;
        }
        else{
            int a = st[top]+st[top-1];
            st[++top] = a;
        }
      
        
    }
    for(int i=top ;i >= 0;i--){
            sum+=st[i];
        }
    return sum;
}