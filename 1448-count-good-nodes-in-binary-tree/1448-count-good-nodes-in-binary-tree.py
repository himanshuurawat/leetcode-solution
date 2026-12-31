# Definition for a binary tree node.
# class TreeNode(object):
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution(object):
    def goodNodes(self, root):
        """
        :type root: TreeNode
        :rtype: int
        """
        count = 0
        stack = [(root, float("-inf"))]

        while stack:
            node, pathMax = stack.pop()

            if node is None:
                continue

            if node.val >= pathMax:
                count += 1
                pathMax = node.val

            stack.append((node.left, pathMax))
            stack.append((node.right, pathMax))

        return count
