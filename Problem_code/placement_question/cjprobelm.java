

public class cjprobelm {
    public static void main(String[] args) {
        String str = "cj?cc?";
        int x=2;
        int y=3;

        moonAndUmbrella(str, x, y);
    }

    public static void moonAndUmbrella(String str,int x,int y){
        char[] arr = str.toCharArray();
    
        for(int i=0;i<arr.length;i++){
            if(arr[i]=='?'){
                int p=i-1;
                while(p>=0 && arr[p]=='?'){
                    p--;
                }
    
                int n=i+1;
                while(n<arr.length && arr[n]=='?'){
                    n++;
                }
    
                if (p >= 0 && arr[p] != '?') {
                    arr[i] = arr[p];
                } else if (n < arr.length && arr[n] != '?') {
                    arr[i] = arr[n];
                } else {
                    arr[i] = 'c';
                }
            }
        }
    
        int cost = 0;
        for(int i = 1; i < arr.length; i++){
            if (arr[i - 1] == 'c' && arr[i] == 'j') {
                cost += x;
            } else if (arr[i - 1] == 'j' && arr[i] == 'c') {
                cost += y;
            }
        }
    
        System.out.println(cost);
    }
    
}
