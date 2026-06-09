class Solution {
    public int subtractProductAndSum(int n) {
        int p=1,s=0;
        int length = String.valueOf(n).length();
        for(int i=0;i<length;i++)
        {
            int x=n%10;
            n=n/10;
            p*=x;
            s+=x;
        }
        int Result=p-s;
        return Result;
    }
}
