/**
 * Definition for a binary tree node.
 * struct TreeNode {
 *     int val;
 *     TreeNode *left;
 *     TreeNode *right;
 *     TreeNode() : val(0), left(nullptr), right(nullptr) {}
 *     TreeNode(int x) : val(x), left(nullptr), right(nullptr) {}
 *     TreeNode(int x, TreeNode *left, TreeNode *right) : val(x), left(left), right(right) {}
 * };
 */
class Solution {
public:
    int goodNodes(TreeNode* root) {
        int count = 0;
        stack<pair<TreeNode*, int>> st;
        st.push({root, INT_MIN});

        while (!st.empty()) {
            pair<TreeNode*, int> cur = st.top();
            st.pop();

            TreeNode* node = cur.first;
            int pathMax = cur.second;

            if (node == nullptr) {
                continue;
            }

            if (node->val >= pathMax) {
                count++;
                pathMax = node->val;
            }

            st.push({node->left, pathMax});
            st.push({node->right, pathMax});
        }

        return count;
    }
};
