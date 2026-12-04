Java Maven Starter
##################

Java, maven based playground starter project.

|ci| |codecov|

-----

.. contents::

.. section-numbering::

Features
========

This starter includes:

* **Logback** - Console and rotating file logging - see `logback.xml`_
* **JUnit + Hamcrest** - Testing frameworks
* **Executable jar creation** - See maven-shade-plugin plugin section in `pom.xml`_
* **GitHub Actions CI with Codecov** - Build and test on Java 17, 21 and 25 on Linux, macOS and Windows,
  with a coverage report - see `.github/workflows/ci.yml`_
* **Basic maven profiles with parameter injection** - See `temp.properties`_ and `pom.xml`_
* **Code quality tools** - Checkstyle, PMD and SpotBugs (with Find Security Bugs) configuration - see `pom.xml`_
  and the `tools folder`_
* **Build hygiene** - Maven wrapper, Maven and Java version checks (enforcer), pinned plugin versions and
  reproducible builds
* **Dependency updates** - Grouped monthly Dependabot updates for Maven and GitHub Actions - see `dependabot.yml`_
* **GitHub templates** - Issue and PR templates, code owners and a stale issues workflow - see `.github folder`_,
  and community files in the root folder

Requirements
============

* Java 17 or newer
* Nothing else: the Maven wrapper (``mvnw``) downloads the right Maven version on first use

Usage
=====

Create your project
-------------------

Click **Use this template** on the GitHub page to create a new repository from this one, or clone it.

Then make it your own:

#. In `pom.xml`_, change ``groupId``, ``artifactId``, ``name``, ``description``, ``url``, ``scm``,
   ``issueManagement`` and ``developers``
#. Rename the ``com.yevgenyk`` package in ``src/main/java`` and ``src/test/java``
#. Update the main class in the maven-shade-plugin configuration and the ``com.yevgenyk`` logger in `logback.xml`_
#. Update `.github/CODEOWNERS`_, the ``assignees`` in `dependabot.yml`_ and the links and badges in this file
#. For the coverage report, add your repository to `Codecov <https://codecov.io>`_ and save its upload token as
   a ``CODECOV_TOKEN`` repository secret

Build and run
-------------

Build, run the tests and all code quality checks, and create the executable jar:

.. code-block:: bash

    ./mvnw verify

On Windows, use ``mvnw.cmd`` instead of ``./mvnw``.

Run the executable jar:

.. code-block:: bash

    java -jar target/java-maven-starter-1.0.0-SNAPSHOT.jar

Build with the ``production`` profile instead of the default ``development`` profile:

.. code-block:: bash

    ./mvnw verify -DSYSTEM_PROPERTY_NAME=production

Meta
====

Authors
-------

`yevgenykuz <https://github.com/yevgenykuz>`_

License
-------

`MIT License <LICENSE>`_


-----

.. _`logback.xml`: src/main/resources/logback.xml
.. _`pom.xml`: pom.xml
.. _`.github/workflows/ci.yml`: .github/workflows/ci.yml
.. _`temp.properties`: src/main/resources/temp.properties
.. _`tools folder`: tools
.. _`dependabot.yml`: .github/dependabot.yml
.. _`.github/CODEOWNERS`: .github/CODEOWNERS
.. _`.github folder`: .github

.. |ci| image:: https://github.com/yevgenykuz/java-maven-starter/actions/workflows/ci.yml/badge.svg?branch=main
    :target: https://github.com/yevgenykuz/java-maven-starter/actions/workflows/ci.yml?query=branch%3Amain
    :alt: GitHub CI

.. |codecov| image:: https://codecov.io/gh/yevgenykuz/java-maven-starter/branch/main/graph/badge.svg
    :target: https://codecov.io/gh/yevgenykuz/java-maven-starter/branch/main
    :alt: Test coverage
