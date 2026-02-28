public class pair {
    public int first;
    public int second;

    public pair(int first, int second) {
        this.first = first;
        this.second = second;
    }
    
    public boolean equals(pair x) {
        return (x.first==this.first) && (x.second==this.second);
    }
}
