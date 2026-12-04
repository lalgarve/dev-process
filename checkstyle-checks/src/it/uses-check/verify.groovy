// The sample build has one test method without "// when": the check must report it.
def log = new File(basedir, 'build.log').text
def expected = "SampleTest.java:8:5: Test method 'sendsTheEmail' has no '// when' comment: mark the action under test. [GivenWhenThen]"
assert log.contains(expected) : "violation not reported; expected: ${expected}"
