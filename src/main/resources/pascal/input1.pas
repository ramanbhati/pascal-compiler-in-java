program AddTwoNumbers;

var
  num1, num2: integer;
  sum: integer;

begin
  // Prompt the user to enter the first number
  writeln('Enter the first number:');
  readln(num1); // Read the first number from the user

  // Prompt the user to enter the second number
  writeln('Enter the second number:');
  readln(num2); // Read the second number from the user

  // Calculate the sum
  sum := num1 + num2;

  // Display the result
  writeln('The sum of ', num1, ' and ', num2, ' is: ', sum);

  readln; // Keep the console window open until a key is pressed (for some compilers)
end.