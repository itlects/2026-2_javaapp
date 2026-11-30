# Verification

53 checks passed on Linux with JDK 21, Maven 3.9.9, Tomcat 10.1.62 and actual MySQL 8.0.46.

See [verification.json](verification.json) for individual checks. Tests used port 3307; classroom instructions use 3306. Tested registration, duplicate handling, PBKDF2 authentication, SQL binding, HTML escaping, member search and full lists, personal isolation, CSRF, logout, forward/redirect, and persistence after restarting MySQL and Tomcat. Nine actual browser screenshots are included. Windows/Eclipse GUI was not directly run.
