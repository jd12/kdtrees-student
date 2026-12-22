# KD Trees

## Open it in VS Code

You need Java 21, Git, and VS Code with the **Extension Pack for Java**. There is nothing else to install: JUnit and `algs4.jar` are in `libs/`.

1. Clone your copy, then in VS Code choose **File**, **Open Folder**, and pick the project's own folder (the one with this README in it).
2. Press **Yes, I trust the authors**. Wait for **Java: Ready** at the bottom of the window. The first time takes a minute.

*You should see* no red file names under `src`.

**Run the tests.** Click the flask icon on the left edge, then the play button at the top. Click one test to see why it failed, or right-click it and choose **Debug Test**. From a terminal (on Windows, Git Bash):

```
bash scripts/test.sh
bash scripts/test.sh KdTreeTest
```

`PASS` and `FAIL` mean what they say. `....` is a test that is still yours to write.

**Run a program.** Open its file and click **Run** above `main`, or press F5 and pick one from the list (Mac: Fn+F5). From a terminal:

```
bash scripts/run.sh RangeSearchVisualizer kdtree-test-files/circle100.txt
```

Work on a branch named `development`: `git switch -c development`. Commit and push at the end of each class.

**Project Specification**
https://coursera.cs.princeton.edu/algs4/assignments/kdtree/specification.php

**FAQs and Tips**
https://coursera.cs.princeton.edu/algs4/assignments/kdtree/faq.php

[input800k.txt](https://drive.google.com/file/d/1_aY4bQA21HAOk34qdz95ZSvA2bqbj39K/view?usp=sharing)

[input1m.txt](https://drive.google.com/file/d/1h0JxZVWFXQGtIzoJEoHnwIP0TOB3abs7/view?usp=sharing)
