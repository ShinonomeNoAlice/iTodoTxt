# todo.txt格式
[![Gitter](https://img.shields.io/gitter/room/todotxt/todotxt.svg)]（https://gitter.im/todotxt/todotxt）

todo.txt的何处和如何处理。

todo.txt的第一个也是最重要的规则：

> todo.txt文本文件中的一行表示一个任务。


## 为什么要纯文本？

纯文本是软件和操作系统不可知论。它是可搜索的，便携式的，轻巧的，并且容易被操纵。它是非结构化的。当别人的Web服务器下降或您的Outlook .pst文件损坏时，它可以工作。没有出口和导入，没有数据库，标签，标志或星星或优先级或_insert公司名称在此处_诱导的规则，对您可以做什么也不能做。


## 有效的待办事项清单的3个轴

使用todo.txt中的特殊符号，您可以创建一个可通过3个键轴切片的列表。


### 优先事项
您的待办事项列表应该能够告诉您下一个最重要的事情要做什么 - 无论是通过项目，上下文还是整体。您可以选择将任务分配为优先级，将其泡出到列表的顶部。


### 项目
向前发展大型项目的唯一方法是解决与之相关的小型子任务。你的`todo.txt`应该能够列出特定于项目的所有任务。

为了沿着“清理车库”之类的项目进行，我的任务列表应该为我采取下一个逻辑措施，以便将该项目移动。 “清理车库”不是一个好的待办事项；但是，“清理车库”项目中的“致电商誉安排接送”。


### 语境
[Getting Things Done](https://en.wikipedia.org/wiki/Getting_Things_Done)作者戴维·艾伦（David Allen）建议按上下文分配您的任务列表 - 即，您将在工作中工作的地点和情况。您需要发送的消息进入`@email`语境;打电话`@phone`，家庭项目`@home`.

这样，当您用手机在车上有几分钟的时间时，您可以轻松检查您的`@phone`任务并在有机会的时候打一两个电话。

这一切都可能`todo.txt`.



## `todo.txt`格式规则

<img src ="description-zh.svg" width ="100%" alt="格式规则示例图">

你的`todo.txt`是一个纯文本文件。为了利用结构化任务元数据，例如优先级，项目，上下文，创建和完成日期，有一些简单但灵活的文件格式规则。

从哲学上讲，`todo.txt`文件格式有两个目标：

- 文件内容应是可读的，而无需除非纯文本查看器或编辑器以外的任何工具。
- 用户可以以明智的预期方式以纯文本编辑器来操纵文件内容。例如，可以按字母顺序排序行的文本编辑器应该能够以有意义的方式对任务列表进行分类。

这两个目标是为什么行以优先级和/或日期开头的原因，以便可以通过优先级或时间对它们进行排序，并且已完成的项目标记为`x`，这两者都位于字母顺序的列表的底部，看起来像是填充的复选框。

这是其余的。


## 不完整任务：3个格式规则

todo.txt的美丽是它是完全非结构化的。您可以附加到每个任务的字段仅受您的想象力的限制。要开始，请使用特殊符号表示任务上下文（例如`@phone`），项目（例如`+GarageSale`）和优先级（例如`(A)` ).

todo.txt文件可能看起来如下：

```
(A) Thank Mom for the meatballs @phone
(B) Schedule Goodwill pickup +GarageSale @phone
Post signs around the neighborhood +GarageSale
@GroceryStore pies
```

搜索和过滤`@phone`上下文项目将输出：

```
(A) Thank Mom for the meatballs @phone
(B) Schedule Goodwill pickup +GarageSale @phone
```

只是看到`+GarageSale`项目项目将输出：

```
(B) Schedule Goodwill pickup +GarageSale @phone
Post signs around the neighborhood +GarageSale
```

当前Todo有三个格式规则。

### 规则1：如果存在优先级，则始终首先出现。

优先级是来自括号中的A-Z的大写字符，然后是空间。

此任务有一个优先事项：

```
(A) Call Mom
```

这些任务没有任何优先级：

```
Really gotta call Mom (A) @phone @someday
(b) Get back to the boss
(B)->Submit TPS report
```


### 规则2：任务的创建日期可以在优先级和空间之后直接出现。

如果没有优先级，则首先出现创建日期。如果创建日期存在，则应采用格式`YYYY-MM-DD`.

这些任务具有创建日期：

```
2011-03-02 Document +TodoTxt task format
(A) 2011-03-02 Call Mom
```

此任务没有创建日期：

```
(A) Call Mom 2011-03-02
```


### 规则3：上下文和项目可能出现在行_AFTER_优先级/预读日期中的任何位置。

- 一个 *上下文 *之前是一个空间和一个符号（`@`).
- 一个 *项目 *之前有一个空间和一个符号（`+`).
- 一个 *项目 *或 *上下文 *包含任何非Whitespace字符。
- *任务 *可能具有零，一个或多个 *项目 *和 *上下文 *。

例如，此任务是`+Family`和`+PeaceLoveAndHappiness`项目以及`@iphone`和`@phone`上下文：

```
(A) Call Mom +Family +PeaceLoveAndHappiness @iphone @phone
```

此任务没有上下文：

```
Email SoAndSo at soandso@example.com
```

此任务没有项目：

```
Learn how to add 2+2
```



## 完成任务：2个格式规则

两件事表明一项任务已经完成。


### 规则1：完成的任务以小写X字符开始（`x`).

如果任务以`x`（案例敏感和小写）然后直接进行空间，标记为完整。

这是一个完整的任务：

```
x 2011-03-03 Call Mom
```

这些不是完整的任务。

```
xylophone lesson
X 2012-01-01 Make resolutions
(A) x Find ticket prices
```

我们使用小写X，以便完成任务使用标准排序工具将任务底部排序。


### 规则2：完成日期直接出现在X之后，并由空间隔开。

例如：

```
x 2011-03-02 2011-03-01 Review Tim's pull request +TodoTxtTouch @github
```

如果您已将创建日期预先完成，则完成后，它将在完成日期后直接出现。这是您完成的任务使用标准排序工具按日期进行排序。许多todo.txt客户端就完成任务完成的优先级。要保留它，请使用`key:value`下面描述的格式（例如`pri:A`)

在完整的日期（必需的日期）中，如果您使用了预审算的日期（可选），则可以计算完成任务花费多少天。



## 其他文件格式定义

工具开发人员可以为额外的元数据定义其他格式规则。

开发人员应使用格式`key:value`定义其他元数据（例如`due:2010-01-02`作为到期日）。

两个都`key`和`value`必须由非旋转字符组成，不是结肠。只有一个结肠分开`key`和`value`.
