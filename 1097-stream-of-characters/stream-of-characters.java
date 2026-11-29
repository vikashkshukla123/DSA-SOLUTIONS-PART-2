 public class TrieNode{
        public boolean isEnd;
        public TrieNode children[];


        public TrieNode(){
            this.isEnd = false;
            children = new TrieNode[26];
            for(int i = 0; i < 26; i++){
                children[i] = null;
            }
        }


        public void insertIntoTrie(String s,TrieNode root){
            int n = s.length();
            TrieNode crawl = new TrieNode();
            crawl = root;

            for(int i = n-1; i >= 0; i--){
                int idx = s.charAt(i) - 'a';
                if(crawl.children[idx] == null){
                    TrieNode curr = new TrieNode();
                    crawl.children[idx] = curr;

                }
                crawl = crawl.children[idx];

                if(i == 0){
                    crawl.isEnd = true;
                }
            }
        }
        public boolean search(String s,TrieNode root){
            int n = s.length();
            TrieNode crawl = new TrieNode();
            crawl = root;
            for(int i = n-1; i >= 0; i--){
                int idx = s.charAt(i) - 'a';
                if(crawl.children[idx] == null){
                    return false;
                }
                crawl = crawl.children[idx];

                if(crawl.isEnd){
                    return true;
                }
             }


             return false;


        }



    }
class StreamChecker {
    StringBuilder s = new StringBuilder();
    TrieNode trie = new TrieNode();
    TrieNode root = new TrieNode();


    public StreamChecker(String[] words) {
        int n = words.length;
        for(int i = 0; i < n; i++){
           String s = words[i];
            trie.insertIntoTrie(s,root);
           }
    }
    
    public boolean query(char letter) {
        s.append(letter);
        return trie.search(s.toString(),root);
        
    }
}

/**
 * Your StreamChecker object will be instantiated and called as such:
 * StreamChecker obj = new StreamChecker(words);
 * boolean param_1 = obj.query(letter);
 */