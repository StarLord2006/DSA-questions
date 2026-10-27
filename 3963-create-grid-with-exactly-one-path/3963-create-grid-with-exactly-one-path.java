class Solution {
    public String[] createGrid(int m, int n) {
        String[] arr=new String[m];
        StringBuilder s=new StringBuilder();
        for(int i=0;i<n;i++){
            s.append('.');
        }
        arr[0]=s.toString();
        for(int i=1;i<m;i++){
            StringBuilder s2=new StringBuilder();
            for(int j=0;j<n-1;j++){
                s2.append('#');
            }
            s2.append('.');
            arr[i]=s2.toString();
        }
        return arr;
    }
    
}