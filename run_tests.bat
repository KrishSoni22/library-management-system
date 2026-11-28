@echo off
setlocal enabledelayedexpansion

echo ========================================================
echo Running Library Management System Test Suite
echo ========================================================

javac *.java
if errorlevel 1 (
    echo Compilation failed!
    exit /b 1
)

echo [1/6] Running sample.txt...
java Main < sample.txt > out_sample.txt
fc out_sample.txt expected_sample.txt > nul
if errorlevel 1 (
    echo FAIL: sample.txt
    fc out_sample.txt expected_sample.txt
    exit /b 1
) else (
    echo PASS: sample.txt
)

echo [2/6] Running test_item_not_found.txt...
java Main < tests\test_item_not_found.txt > out_test1.txt
fc out_test1.txt tests\expected_item_not_found.txt > nul
if errorlevel 1 (
    echo FAIL: test_item_not_found.txt
    fc out_test1.txt tests\expected_item_not_found.txt
    exit /b 1
) else (
    echo PASS: test_item_not_found.txt
)

echo [3/6] Running test_member_not_found.txt...
java Main < tests\test_member_not_found.txt > out_test2.txt
fc out_test2.txt tests\expected_member_not_found.txt > nul
if errorlevel 1 (
    echo FAIL: test_member_not_found.txt
    fc out_test2.txt tests\expected_member_not_found.txt
    exit /b 1
) else (
    echo PASS: test_member_not_found.txt
)

echo [4/6] Running test_item_not_available.txt...
java Main < tests\test_item_not_available.txt > out_test3.txt
fc out_test3.txt tests\expected_item_not_available.txt > nul
if errorlevel 1 (
    echo FAIL: test_item_not_available.txt
    fc out_test3.txt tests\expected_item_not_available.txt
    exit /b 1
) else (
    echo PASS: test_item_not_available.txt
)

echo [5/6] Running test_item_not_on_loan.txt...
java Main < tests\test_item_not_on_loan.txt > out_test4.txt
fc out_test4.txt tests\expected_item_not_on_loan.txt > nul
if errorlevel 1 (
    echo FAIL: test_item_not_on_loan.txt
    fc out_test4.txt tests\expected_item_not_on_loan.txt
    exit /b 1
) else (
    echo PASS: test_item_not_on_loan.txt
)

echo [6/6] Running test_borrow_limits_all_types.txt...
java Main < tests\test_borrow_limits_all_types.txt > out_test5.txt
fc out_test5.txt tests\expected_borrow_limits_all_types.txt > nul
if errorlevel 1 (
    echo FAIL: test_borrow_limits_all_types.txt
    fc out_test5.txt tests\expected_borrow_limits_all_types.txt
    exit /b 1
) else (
    echo PASS: test_borrow_limits_all_types.txt
)

echo ========================================================
echo ALL TESTS PASSED SUCCESSFULLY! ZERO DIFFERENCES!
echo ========================================================
