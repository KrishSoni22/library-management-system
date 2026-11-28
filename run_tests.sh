#!/usr/bin/env bash
set -e

echo "========================================================"
echo "Running Library Management System Test Suite (Linux/Mac)"
echo "========================================================"

javac *.java
echo "Compilation successful."

echo "[1/7] Running sample.txt..."
java Main < sample.txt > out_sample.txt
diff -u --strip-trailing-cr out_sample.txt expected_sample.txt
echo "PASS: sample.txt"

echo "[2/7] Running test_item_not_found.txt..."
java Main < tests/test_item_not_found.txt > out_test1.txt
diff -u --strip-trailing-cr out_test1.txt tests/expected_item_not_found.txt
echo "PASS: test_item_not_found.txt"

echo "[3/7] Running test_member_not_found.txt..."
java Main < tests/test_member_not_found.txt > out_test2.txt
diff -u --strip-trailing-cr out_test2.txt tests/expected_member_not_found.txt
echo "PASS: test_member_not_found.txt"

echo "[4/7] Running test_item_not_available.txt..."
java Main < tests/test_item_not_available.txt > out_test3.txt
diff -u --strip-trailing-cr out_test3.txt tests/expected_item_not_available.txt
echo "PASS: test_item_not_available.txt"

echo "[5/7] Running test_item_not_on_loan.txt..."
java Main < tests/test_item_not_on_loan.txt > out_test4.txt
diff -u --strip-trailing-cr out_test4.txt tests/expected_item_not_on_loan.txt
echo "PASS: test_item_not_on_loan.txt"

echo "[6/7] Running test_borrow_limits_all_types.txt..."
java Main < tests/test_borrow_limits_all_types.txt > out_test5.txt
diff -u --strip-trailing-cr out_test5.txt tests/expected_borrow_limits_all_types.txt
echo "PASS: test_borrow_limits_all_types.txt"

echo "[7/7] Running test_reservations.txt..."
java Main < tests/test_reservations.txt > out_res.txt
diff -u --strip-trailing-cr out_res.txt tests/expected_reservations.txt
echo "PASS: test_reservations.txt"

echo "========================================================"
echo "ALL 7 TEST SUITES PASSED WITH ZERO DIFFERENCES!"
echo "========================================================"
