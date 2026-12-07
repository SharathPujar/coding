package com.example.coding.graphs.datastructures.unionfind.exercises.must;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Accounts Merge.
 *
 * <p>Problem: Given a list of {@code accounts} where each element {@code accounts[i]} is a list of strings,
 * the first element {@code accounts[i][0]} is a name, and the rest of the elements are emails representing
 * emails of that account. Two accounts definitely belong to the same person if there is some common email
 * to both accounts (accounts of the same person always have the same name). After merging the accounts,
 * return the accounts in the format: first element is the name, and the rest of the elements are distinct
 * emails in sorted order. The accounts themselves can be returned in any order.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= accounts.length <= 1000}</li>
 *   <li>{@code 2 <= accounts[i].length <= 10}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: accounts = [["John","johnsmith@mail.com","john_newyork@mail.com"],["John","johnsmith@mail.com","john00@mail.com"],["Mary","mary@mail.com"],["John","johnnybravo@mail.com"]]
 * Output: [["John","john00@mail.com","john_newyork@mail.com","johnsmith@mail.com"],["Mary","mary@mail.com"],["John","johnnybravo@mail.com"]]
 * Explanation: Accounts 0 and 1 share "johnsmith@mail.com", so they merge and their emails are sorted.
 * Accounts 2 ("Mary") and 3 ("John" with "johnnybravo@mail.com") share no emails with others and stay separate.
 * </pre>
 *
 * <p>Technique: Usages &gt; Checking Equivalence Relations.
 */
public class AccountsMerge {

    /**
     * Merges accounts sharing at least one common email into sorted equivalence classes.
     *
     * @param accounts list of accounts {@code [name, email1, email2, ...]}
     * @return merged accounts with distinct sorted emails per account
     */
    public static List<List<String>> accountsMerge(List<List<String>> accounts) {
        // TODO: Union emails (or account indices) that share a common email, then group and sort emails.
        return new ArrayList<>();
    }

    public static void main(String[] args) {
        check("Merge shared John accounts",
                List.of(
                        List.of("John", "johnsmith@mail.com", "john_newyork@mail.com"),
                        List.of("John", "johnsmith@mail.com", "john00@mail.com"),
                        List.of("Mary", "mary@mail.com"),
                        List.of("John", "johnnybravo@mail.com")
                ),
                List.of(
                        List.of("John", "john00@mail.com", "john_newyork@mail.com", "johnsmith@mail.com"),
                        List.of("Mary", "mary@mail.com"),
                        List.of("John", "johnnybravo@mail.com")
                ));

        check("All distinct people",
                List.of(
                        List.of("Gabe", "Gabe0@m.co", "Gabe3@m.co", "Gabe1@m.co"),
                        List.of("Kevin", "Kevin3@m.co", "Kevin5@m.co", "Kevin0@m.co"),
                        List.of("Ethan", "Ethan5@m.co", "Ethan4@m.co", "Ethan0@m.co")
                ),
                List.of(
                        List.of("Gabe", "Gabe0@m.co", "Gabe1@m.co", "Gabe3@m.co"),
                        List.of("Kevin", "Kevin0@m.co", "Kevin3@m.co", "Kevin5@m.co"),
                        List.of("Ethan", "Ethan0@m.co", "Ethan4@m.co", "Ethan5@m.co")
                ));

        check("Transitive chain with duplicate emails",
                List.of(
                        List.of("Alex", "a@m.co", "b@m.co", "a@m.co"),
                        List.of("Alex", "b@m.co", "c@m.co"),
                        List.of("Alex", "c@m.co", "d@m.co")
                ),
                List.of(
                        List.of("Alex", "a@m.co", "b@m.co", "c@m.co", "d@m.co")
                ));

        check("Empty input", List.of(), List.of());
    }

    private static List<List<String>> normalizeOuterOrder(List<List<String>> accounts) {
        List<List<String>> copy = new ArrayList<>();
        for (List<String> acc : accounts) {
            copy.add(new ArrayList<>(acc));
        }
        copy.sort(Comparator.comparing(a -> String.join("|", a)));
        return copy;
    }

    private static void check(String name, List<List<String>> input, List<List<String>> expected) {
        List<List<String>> actual = accountsMerge(input);
        List<List<String>> normExpected = normalizeOuterOrder(expected);
        List<List<String>> normActual = normalizeOuterOrder(actual);
        String status = normActual.equals(normExpected) ? "PASS" : "FAIL";
        System.out.printf("%s [%s]: expected=%s, actual=%s%n",
                status, name, normExpected, normActual);
    }
}
