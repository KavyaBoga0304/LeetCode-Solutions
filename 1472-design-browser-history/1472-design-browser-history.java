class BrowserHistory {
    ArrayList<String> history = new ArrayList<>();
    int curr = 0;
    int last = 0;
    public BrowserHistory(String homepage) {
        history.add(homepage);
        
    }
    
    public void visit(String url) {
        curr++;
        while (history.size() > curr) {
            history.remove(history.size() - 1);
        }

        history.add(url);
        last = curr;
    }
    public String back(int steps) {
       curr = Math.max(0, curr - steps);
        return history.get(curr);  
    }
    
    public String forward(int steps) {
         curr = Math.min(last, curr + steps);
        return history.get(curr);
    }
}

/**
 * Your BrowserHistory object will be instantiated and called as such:
 * BrowserHistory obj = new BrowserHistory(homepage);
 * obj.visit(url);
 * String param_2 = obj.back(steps);
 * String param_3 = obj.forward(steps);
 */