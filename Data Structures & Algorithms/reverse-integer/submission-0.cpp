class Solution {
public:
    bool greater(const string& a, const string& b) {
        if (a.size() != b.size()) {
            return a.size() > b.size();
        }

        return a > b;
    }

    int reverse(int x) {
        bool negate = false;
        if (x < 0) {
            negate = true;
        }

        string temp = to_string(x);
        if (negate) {
            std::reverse(temp.begin() + 1, temp.end());
        }
        else  {
            std::reverse(temp.begin(), temp.end());
        }

        if (negate) {
            if (greater(temp, to_string(INT32_MIN))) { // negative, so greater means smaller
                return 0;
            }
            else {
                return stoi(temp);
            }
        }
        else {
            if (greater(temp, to_string(INT32_MAX))) {
                return 0;
            }
            else {
                return stoi(temp);
            }
        }

    }
};