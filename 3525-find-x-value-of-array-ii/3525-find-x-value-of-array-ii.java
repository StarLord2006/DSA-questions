
class Solution {

    int n;
    int k;
    int[] nums;
    Node[] tree;

    class Node {

        int product;
        int[] prefix;

        Node() {
            prefix = new int[k];
        }
    }

    public int[] resultArray(int[] nums, int k, int[][] queries) {

        this.nums = nums;
        this.n = nums.length;
        this.k = k;

        tree = new Node[4 * n];

        build(1, 0, n - 1);

        int[] answer = new int[queries.length];

        for (int q = 0; q < queries.length; q++) {

            int index = queries[q][0];
            int value = queries[q][1];
            int start = queries[q][2];
            int x = queries[q][3];

            // Point update: nums[index] = value
            update(1, 0, n - 1, index, value);

            // Query all prefixes of nums[start...n-1]
            Node result = query(1, 0, n - 1, start, n - 1);

            answer[q] = result.prefix[x];
        }

        return answer;
    }

    // ---------------------------------
    // BUILD SEGMENT TREE
    // ---------------------------------

    void build(int node, int left, int right) {

        if (left == right) {

            tree[node] = new Node();

            int remainder = nums[left] % k;

            tree[node].product = remainder;

            // Single element is one non-empty prefix
            tree[node].prefix[remainder] = 1;

            return;
        }

        int mid = left + (right - left) / 2;

        build(node * 2, left, mid);

        build(node * 2 + 1, mid + 1, right);

        tree[node] = merge(tree[node * 2], tree[node * 2 + 1]);
    }

    // ---------------------------------
    // MERGE TWO SEGMENTS
    // ---------------------------------

    Node merge(Node leftNode, Node rightNode) {

        Node result = new Node();

        // Product of the combined segment
        result.product =
            (leftNode.product * rightNode.product) % k;

        // Prefixes completely inside the left segment
        for (int remainder = 0; remainder < k; remainder++) {

            result.prefix[remainder] +=
                leftNode.prefix[remainder];
        }

        // Prefixes that include the complete left segment
        // and some prefix of the right segment
        for (int remainder = 0; remainder < k; remainder++) {

            int newRemainder =
                (leftNode.product * remainder) % k;

            result.prefix[newRemainder] +=
                rightNode.prefix[remainder];
        }

        return result;
    }

    // ---------------------------------
    // POINT UPDATE
    // ---------------------------------

    void update(
        int node,
        int left,
        int right,
        int index,
        int value
    ) {

        if (left == right) {

            tree[node] = new Node();

            int remainder = value % k;

            tree[node].product = remainder;

            tree[node].prefix[remainder] = 1;

            return;
        }

        int mid = left + (right - left) / 2;

        if (index <= mid) {

            update(node * 2, left, mid, index, value);

        } else {

            update(node * 2 + 1, mid + 1, right, index, value);
        }

        tree[node] = merge(tree[node * 2], tree[node * 2 + 1]);
    }

    // ---------------------------------
    // RANGE QUERY
    // ---------------------------------

    Node query(
        int node,
        int left,
        int right,
        int queryLeft,
        int queryRight
    ) {

        // No overlap
        if (right < queryLeft || left > queryRight) {
            return null;
        }

        // Complete overlap
        if (queryLeft <= left && right <= queryRight) {
            return tree[node];
        }

        int mid = left + (right - left) / 2;

        Node leftResult =
            query(node * 2, left, mid, queryLeft, queryRight);

        Node rightResult =
            query(node * 2 + 1, mid + 1, right, queryLeft, queryRight);

        // Only right segment exists
        if (leftResult == null) {
            return rightResult;
        }

        // Only left segment exists
        if (rightResult == null) {
            return leftResult;
        }

        // Important: left + right order must be preserved
        return merge(leftResult, rightResult);
    }
}