// Method 2: Trie (Prefrix Tree)
class WordDictionary {
public:
    // The node itself does not need to know its values - only its parent knows
    class TrieNode {
        public:    
            vector<TrieNode*> children;
            bool word; // is it the end of a word

            TrieNode() {
                children = vector<TrieNode*>(26, nullptr);
                word = false;
            }
    };

    TrieNode* root;

    WordDictionary() {
        root = new TrieNode();
    }
    
    void addWord(string word) {
        TrieNode* cur = root;

        for (const char& c : word) {
            if (cur->children[c - 'a'] == nullptr) {
                cur->children[c - 'a'] = new TrieNode();
            }
            cur = cur->children[c - 'a'];
        }
        cur->word = true; // end of a word
    }
    
    bool backtrack(int index, const string& word, TrieNode* cur) {
        if (index == word.size() && cur->word == true) {
            return true;
        }

        // End of string to find, but still not the end of a word in our KB
        // Ex: We have a -> n -> n, and we have to find "an" -> false
        // This avoid out_of_bound exception
        if (index == word.size()) {
            return false;
        }

        if (word[index] == '.') {
            for (int i = 0; i < 26; ++i) {
                if (cur->children[i] != nullptr) {
                    bool temp = backtrack(index + 1,  word, cur->children[i]);
                    if (temp) {
                        return true;
                    }
                }
            }
            return false;
        }
        else {
            if (cur->children[word[index] - 'a'] == nullptr) {
                return false;
            }
            return backtrack(index + 1, word, cur->children[word[index] - 'a']);
        }
    }

    bool search(string word) {
        return backtrack(0, word, root);
    }
};

/**
 * Your WordDictionary object will be instantiated and called as such:
 * WordDictionary* obj = new WordDictionary();
 * obj->addWord(word);
 * bool param_2 = obj->search(word);
 */