class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        if(n>m){
            return false;
        }
        int withoutChange = 0;
        int withChange = 0;

        for(int j=0; j<m; j++){
            char ch = t.charAt(j);

            if(withChange < n && s.charAt(withChange) == ch){
                withChange++;
} 
withChange = Math.max(withChange, withoutChange + 1);

if(withoutChange < n && s.charAt(withoutChange) == ch){
    withoutChange++;
}
if(withChange == n){
    return true;
}
        }
        return withChange == n;
    }
}