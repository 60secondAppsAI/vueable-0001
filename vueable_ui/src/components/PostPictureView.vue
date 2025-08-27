<template> 


    <div>
        <div class="row card-container">
            <div class="col post-card" v-for="post in posts" :key="post.postId">
                <div class="post-info">
                
                         <div class="post-image">
                            <img :src="require('@/assets/a01.png')" alt="Post image" class="post-img" />
                        </div>

        		<div class="post-name"><a :href="'#post/' +  post.postId"  target="_blank" class="post-link">{{ post.content }}</a></div>
		  	        		<div class="post-detail">{{ post.createdDate }}</div>
	        		<div class="post-detail">{{ post.likes }}</div>
	  
                </div>
            </div>
        </div>
    </div>
</template>
  
<script>

export default {
    components: {
    },
    props: {
        posts: Array,
    },

    methods: {

    },
};
</script>
  
<style scoped>
.card-container {
    display: flex;
    column-gap: 15px;
    flex-wrap: wrap;
    margin: 5px;

}

.card {
    max-width: 230px;

}

.post-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.post-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.post-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.post-info {
    margin-top: 0px;
}

.post-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.post-details p {
    margin-top: 0px;
    text-align: left;
}

.post-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.post-image {
	height: 200px;

}

.post-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
